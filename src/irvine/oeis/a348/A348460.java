package irvine.oeis.a348;

import irvine.oeis.Combiner;
import irvine.oeis.a307.A307720;

/**
 * A348460
 * @author Gregory Morse
 */
public class A348460 extends Combiner {

  /** Construct the sequence. */
  public A348460() {
    super(1, new A307720(), new A307720().skip(1), MIN);
  }
}
