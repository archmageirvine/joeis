package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057164;

/**
 * A127291 Signature-permutation of Elizalde's and Deutsch's 2003 bijection for Dyck paths.
 * @author Gregory Morse
 */
public class A127291 extends A014486 {

  private final boolean mReflectInput;
  private final boolean mReflectOutput;

  /** Construct the sequence. */
  public A127291() {
    this(false, false);
  }

  /**
   * Construct the bijection with optional reflections.
   * @param input reflect the input path
   * @param output reflect the output path
   */
  protected A127291(final boolean input, final boolean output) {
    mReflectInput = input;
    mReflectOutput = output;
  }

  private static int position(final int k, final int length) {
    return k < length / 2 ? 2 * k : 2 * (length - k) - 1;
  }

  @Override
  public Z next() {
    final Z word = mReflectInput ? A057164.bcr(super.next()) : super.next();
    final int length = word.bitLength();
    final int[] stack = new int[length / 2];
    int depth = 0;
    Z path = Z.ZERO;
    // Visit the steps alternately from the two ends. Each matched pair
    // contributes an up-step at whichever endpoint is visited first.
    for (int k = 0; k < length; ++k) {
      final int pos = position(k, length);
      if (word.testBit(length - 1 - k)) {
        stack[depth++] = pos;
      } else {
        path = path.setBit(length - 1 - Math.min(pos, stack[--depth]));
      }
    }
    return Functions.GLOBAL_CATALAN_RANK.z(mReflectOutput ? A057164.bcr(path) : path);
  }
}
