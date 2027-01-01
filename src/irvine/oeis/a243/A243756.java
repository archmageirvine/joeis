package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.a242.A242954;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A243756 Triangle read by rows: T(n,k) = A242954(n)/(A242954(k) * A242954(n-k)).
 * @author Gregory Morse
 */
public class A243756 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A243756() {
    super(new A242954(), Z::multiply, Z::divide);
  }
}
