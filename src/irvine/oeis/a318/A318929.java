package irvine.oeis.a318;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a300.A300216;
import irvine.oeis.a306.A306146;

/**
 * A318929 Intersection of A300216 and A306146.
 * @author Gregory Morse
 */
public class A318929 extends IntersectionSequence {

  /** Construct the sequence. */
  public A318929() {
    super(1, new A300216(), new A306146());
  }
}
