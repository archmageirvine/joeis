package irvine.oeis.a308;

import irvine.oeis.a350.A350929;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308751 a(n) = (2 + Sum_{k = 1..n-1} A095258(k)) / A095258(n).
 * @author Gregory Morse
 */
public class A308751 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A308751() {
    super(1, new A350929(), v -> v.subtract(1));
  }
}
