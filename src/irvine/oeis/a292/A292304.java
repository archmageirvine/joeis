package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.a291.A291698;

/**
 * A292304 a(n) = [x^n] Product_{k&gt;=1} (1 + n^2*x^k).
 * @author Gregory Morse
 */
public class A292304 extends A291698 {

  /** Construct the sequence. */
  public A292304() {
    super(n -> Z.valueOf(n).square());
  }
}
