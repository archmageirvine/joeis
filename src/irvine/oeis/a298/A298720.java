package irvine.oeis.a298;

import java.nio.charset.Charset;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A298720 EBCDIC codes for lower case letters.
 * @author Georg Fischer, Gregory Morse
 */
public class A298720 extends FiniteSequence {

  A298720(final char start) {
    super(1, FINITE, new Z[0]);
    final Charset ebcdic = Charset.forName("IBM037");
    for (char c = start; c < start + 26; ++c) {
      add(Z.valueOf(Byte.toUnsignedInt(String.valueOf(c).getBytes(ebcdic)[0])));
    }
  }

  /** Construct the sequence. */
  public A298720() {
    this('a');
  }
}
