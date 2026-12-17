package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.a291.A291698;

/**
 * A292414 a(n) = [x^n] Product_{k&gt;=1} (1 + 2^n*x^k).
 * @author Gregory Morse
 */
public class A292414 extends A291698 {

  /** Construct the sequence. */
  public A292414() {
    super(n -> Z.ONE.shiftLeft(n));
  }
}
