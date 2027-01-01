package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001607;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A177693 Triangle, read by rows, T(n, k) = p(n)/(p(k)*p(n-k)), where p(n) = Product_{j=1..n} A001607(j).
 * @author Gregory Morse
 */
public class A177693 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A177693() {
    super(new PartialProductSequence(0, new PrependSequence(0, new A001607().skip(1), 1)), Z::multiply, Z::divide);
  }
}
