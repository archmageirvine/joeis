package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A240024 Nonprime EKG sequence, cf. A064413: a(1) = 1, a(2) = 4 and for n &gt; 2, a(n) = smallest composite number not already used which shares a factor with a(n-1).
 * @author Gregory Morse
 */
public class A240024 extends A064413 {

  /** Construct the sequence. */
  public A240024() {
    super(1, 4);
  }

  @Override
  protected Z firstMultiple(final Z p) {
    return p.multiply2();
  }
}
