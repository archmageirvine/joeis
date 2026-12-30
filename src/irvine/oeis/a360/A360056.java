package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.a239.A239903;

/**
 * A360056 a(n) is the position, counted from the right, of the rightmost nonzero value in the n-th nonzero restricted growth string in A239903 and its infinite continuation.
 * @author Gregory Morse
 */
public class A360056 extends A239903 {

  /** Construct the sequence. */
  public A360056() {
    setOffset(1);
    nextWord();
  }

  @Override
  public Z next() {
    final int[] word = nextWord();
    int k = word.length - 1;
    while (word[k] == 0) {
      --k;
    }
    return Z.valueOf(word.length - k);
  }
}
