package irvine.oeis.a335;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A335472 Number of compositions of n matching the pattern (2,1,2).
 * @author Gregory Morse
 */
public class A335472 extends Combiner {

  /** Construct the sequence. */
  public A335472() {
    super(0, new A011782(), new A335473(), SUBTRACT);
  }
}
