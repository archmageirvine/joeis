package irvine.oeis.a305;

import irvine.math.predicate.Predicates;
import irvine.oeis.a273.A273994;

/**
 * A305824 Number of endofunctions on [n] whose cycle lengths are triangular numbers.
 * @author Gregory Morse
 */
public class A305824 extends A273994 {

  /** Construct the sequence. */
  public A305824() {
    super(Predicates.TRIANGULAR::is);
  }
}
