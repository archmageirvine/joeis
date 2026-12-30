package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A248183 Least k such that 1/4 - Sum_{h = 1..k} 1/(h*(h+1)*(h+2)) &lt; 1/n^2.
 * @author Gregory Morse
 */
public class A248183 extends LambdaSequence {

  /** Construct the sequence. */
  public A248183() {
    super(1, n -> Z.valueOf(n).square().multiply2().add(1).sqrt().subtract(1).divide2().max(Z.ONE));
  }
}
