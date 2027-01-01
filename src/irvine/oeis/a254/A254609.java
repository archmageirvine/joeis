package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.a243.A243757;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A254609 Triangle read by rows: T(n,k) = A243757(n)/(A243757(k)*A243757(n-k)).
 * @author Gregory Morse
 */
public class A254609 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A254609() {
    super(new A243757(), Z::multiply, Z::divide);
  }
}
