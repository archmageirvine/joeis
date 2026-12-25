package irvine.oeis.a166;

import irvine.oeis.gf.SandpileProductCount;

/**
 * A166869 a(n) = n * A056219(n+1).
 * @author Gregory Morse
 */
public class A166869 extends SandpileProductCount {

  /** Construct the sequence. */
  public A166869() {
    super(1, false);
  }
}
