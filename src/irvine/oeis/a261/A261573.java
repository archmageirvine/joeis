package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.a005.A005132;

/**
 * A261573 A variation of Recam\u00e1n's sequence A005132: Define a(0) = 0, and for n &gt; 0, a(n) = a(n-1) - (n+2) if positive and not already in the sequence, otherwise a(n) = a(n-1) + (n+2).
 * @author Gregory Morse
 */
public class A261573 extends A005132 {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A261573() {
    super(0, 0, 2);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return super.next();
  }
}
