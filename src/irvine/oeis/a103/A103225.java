package irvine.oeis.a103;

import irvine.math.zi.GaussianLatticePoints;
import irvine.oeis.LambdaSequence;

/**
 * A103225 Number of Gaussian integers z with abs(z) &lt; n and gcd(n,z)=1.
 * @author Gregory Morse
 */
public class A103225 extends LambdaSequence {

  /** Construct the sequence. */
  public A103225() {
    super(1, GaussianLatticePoints::coprime);
  }
}
