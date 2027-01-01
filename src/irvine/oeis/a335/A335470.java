package irvine.oeis.a335;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A335470 Number of compositions of n matching the pattern (1,2,1).
 * @author Gregory Morse
 */
public class A335470 extends Combiner {

  /** Construct the sequence. */
  public A335470() {
    super(0, new A011782(), new A335471(), SUBTRACT);
  }
}
