package irvine.oeis.a327;

import irvine.oeis.a051.A051023;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A327983 Run lengths in A051023, the middle column of rule-30 1-D cellular automaton, when started from a lone 1 cell.
 * @author Gregory Morse
 */
public class A327983 extends RunLengthTransform {

  /** Construct the sequence. */
  public A327983() {
    super(1, new A051023());
  }
}
