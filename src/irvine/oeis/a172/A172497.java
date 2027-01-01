package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a029.A029826;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172497 Triangle T(n, k) = round( c(n)/(c(k)*c(n-k)) ) where c(n) = Product_{j=1..n} A029826(j+10), read by rows.
 * @author Gregory Morse
 */
public class A172497 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172497() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A029826().skip(10), 1)), Z::multiply, ROUND);
  }
}
