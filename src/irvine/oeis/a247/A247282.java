package irvine.oeis.a247;

import irvine.oeis.a001.A001317;
import irvine.oeis.transform.RunLengthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;
import java.util.function.Function;

/**
 * A247282 Run Length Transform of A001317.
 * @author Gregory Morse
 */
public class A247282 extends RunLengthTransformSequence {

  /** Construct the sequence. */
  public A247282() {
    super(0, new SimpleTransformSequence(1, new A001317(), Function.identity()));
  }
}
