package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.a291.A291698;

/**
 * A318246 a(n) = [x^n] Product_{k&gt;=1} (1 + 3^n*x^k).
 * @author Gregory Morse
 */
public class A318246 extends A291698 {

  /** Construct the sequence. */
  public A318246() {
    super(n -> Z.THREE.pow(n));
  }
}
