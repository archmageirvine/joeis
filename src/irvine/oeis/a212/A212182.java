package irvine.oeis.a212;

import irvine.oeis.base.HighlyCompositeFactorizationArray;

/**
 * A212182 Irregular triangle read by rows T(n,k): T(1,1) = 0; for n &gt; 1, row n lists exponents of distinct prime factors of the n-th highly composite number (A002182(n)), where column k = 1, 2, 3, ..., omega(A002182(n)) = A108602(n).
 * @author Gregory Morse
 */
public class A212182 extends HighlyCompositeFactorizationArray {

  /** Construct the sequence. */
  public A212182() {
    super(Mode.EXPONENTS);
  }
}
