package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A305876 a(n) = Fibbinary(2^n).
 * @author Gregory Morse
 */
public class A305876 extends LambdaSequence {

  /** Construct the sequence. */
  public A305876() {
    super(0, n -> Zeckendorf.encode(Z.ONE.shiftLeft(n)));
  }
}
