package irvine.oeis;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import irvine.math.z.Z;

/**
 * Check indexed OEIS vectors selected by tools/changed-sequences.py.
 * @author Gregory Morse
 */
public final class ChangedSequences {

  private ChangedSequences() { }

  private static void check(final String id, final int offset, final String[] terms) throws IOException, UnimplementedException {
    final Sequence seq = SequenceFactory.sequence(id);
    try {
      if (seq.getOffset() != offset) {
        throw new AssertionError(id + " expected offset " + offset + ", got " + seq.getOffset());
      }
      final int count = Math.min(terms.length, AbstractSequenceTest.testLimit(id));
      if (seq instanceof DeadSequence || count <= 0) {
        System.out.println("SKIP " + id);
        return;
      }
      for (int k = 0; k < count; ++k) {
        final Z term = seq.next();
        if (term == null || !terms[k].equals(term.toString())) {
          throw new AssertionError(id + "(" + (offset + k) + ") expected " + terms[k] + ", got " + term);
        }
      }
      System.out.println("PASS " + id + " " + count + "/" + terms.length);
    } finally {
      if (seq instanceof Closeable) {
        ((Closeable) seq).close();
      }
    }
  }

  /**
   * Read one A-number, offset and comma-separated DATA per line.
   * @param args unused
   * @throws IOException on input error
   * @throws UnimplementedException if the sequence cannot be constructed
   */
  public static void main(final String[] args) throws IOException, UnimplementedException {
    try (final BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
      String line;
      while ((line = in.readLine()) != null) {
        final String[] fields = line.split(" ", 3);
        System.out.println("START " + fields[0]);
        check(fields[0], Integer.parseInt(fields[1]), fields[2].split(","));
      }
    }
  }
}
