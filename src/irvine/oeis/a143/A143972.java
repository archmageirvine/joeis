package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143972 Eigentriangle by rows, A143971 * (A108300 * 0^(n-k)); 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143972 extends Eigentriangle {

  /** Construct the sequence. */
  public A143972() {
    super(1, new LambdaSequence(0, n -> Z.valueOf(n).multiply(3).add(1)), Input.COLUMN);
  }
}
