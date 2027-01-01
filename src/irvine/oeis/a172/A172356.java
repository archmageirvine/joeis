package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a078.A078012;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172356 Triangle T(n, k) = round( c(n)/(c(k)*c(n-k)) ), where c(n) = Product_{j=1..n} A078012(j+3), read by rows.
 * @author Gregory Morse
 */
public class A172356 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172356() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A078012().skip(3), 1)), Z::multiply, ROUND);
  }
}
