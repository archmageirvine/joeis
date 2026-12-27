package irvine.oeis.a080;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A080272 Orbit size of each tree A080263(n) under Donaghey's "Map M" Catalan automorphism.
 * @author Gregory Morse
 */
public class A080272 extends Sequence0 {

  private final Sequence mTrees;
  private int mRead;
  private int mWrite;

  A080272(final Sequence trees) {
    mTrees = trees;
  }

  /** Construct the sequence. */
  public A080272() {
    this(new A080263());
  }

  private void reflect(final boolean[] input, final boolean[] output) {
    // Read the reversed complement, including the implicit final leaf.
    // Writing postorder from right to left simultaneously reflects the tree.
    final boolean branch = mRead < input.length && !input[mRead++];
    if (branch) {
      reflect(input, output);
      reflect(input, output);
    }
    output[mWrite++] = branch;
  }

  @Override
  public Z next() {
    final Z code = mTrees.next();
    final boolean[] start = new boolean[code.bitLength() + 1];
    for (int k = 0; k < code.bitLength(); ++k) {
      start[k + 1] = code.testBit(k);
    }
    boolean[] a = start.clone();
    boolean[] b = new boolean[a.length];
    long count = 0;
    do {
      mRead = 1;
      mWrite = 0;
      reflect(a, b);
      final boolean[] t = a;
      a = b;
      b = t;
      ++count;
    } while (!Arrays.equals(a, start));
    return Z.valueOf(count);
  }
}
