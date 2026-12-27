package irvine.oeis.a261;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A261232 a(n) = number of steps to reach 0 when starting from k = 3^n and repeatedly applying the map that replaces k with k - (sum of digits in base-3 representation of k).
 * @author Gregory Morse
 */
public class A261232 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A261232() {
    super(0, new A261233(), t -> t.add(1));
  }
}
