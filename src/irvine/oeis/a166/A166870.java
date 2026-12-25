package irvine.oeis.a166;

import irvine.oeis.gf.SandpileProductCount;

/**
 * A166870 a(n) = n*(n-1)*A056219(n+1).
 * @author Gregory Morse
 */
public class A166870 extends SandpileProductCount {

  /** Construct the sequence. */
  public A166870() {
    super(2, true);
  }
}
