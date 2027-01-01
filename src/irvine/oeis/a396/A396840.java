package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a002.A002109;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A396840 Triangle of numbers T(n,k) = H(n)/(H(k)*H(n-k)) read by rows as k = 0..n for row n &gt;= 0, where H(n) = Product_{k=0..n} k^k is the hyperfactorial of n (A002109).
 * @author Gregory Morse
 */
public class A396840 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A396840() {
    super(new A002109(), Z::multiply, Z::divide);
  }
}
