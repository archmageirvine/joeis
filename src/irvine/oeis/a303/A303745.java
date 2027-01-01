package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a323.A323169;

/**
 * A303745 Totients t where gcd({x: phi(x)=t}) &gt; 1.
 * @author Gregory Morse
 */
public class A303745 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A303745() {
    super(1, 1, new A323169(), gcd -> gcd.compareTo(Z.ONE) > 0);
  }
}
