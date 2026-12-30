package irvine.oeis.a094;

import irvine.math.z.Z;

/**
 * A094542 Denominator of Product_{k=0..n} ((2*k+1)/(2*k+2))^((-1)^t(k)) where t(k)=A010060(k) (Thue-Morse sequence).
 * @author Gregory Morse
 */
public class A094542 extends A094541 {

  @Override
  public Z next() {
    return nextProduct().den();
  }
}
