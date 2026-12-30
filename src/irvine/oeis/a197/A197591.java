package irvine.oeis.a197;

import irvine.math.cr.CR;

/**
 * A197591 Decimal expansion of least x&gt;0 satisfying f(x)=m/3, where m is the maximal value of f(x)=cos(x)^2+sin(2x)^2.
 * @author Gregory Morse
 */
public class A197591 extends A197589 {

  /** Construct the sequence. */
  public A197591() {
    super(1, 2, CR.valueOf(25).divide(48), 12);
  }
}
