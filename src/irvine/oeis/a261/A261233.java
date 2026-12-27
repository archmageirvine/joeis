package irvine.oeis.a261;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A261233 a(n) = number of steps to reach 0 when starting from k = (3^n)-1 and repeatedly applying the map that replaces k with k - (sum of digits in base-3 representation of k).
 * @author Gregory Morse
 */
public class A261233 extends PartialSumSequence {

  /** Construct the sequence. */
  public A261233() {
    super(0, new PrependSequence(new A261234(), 0));
  }
}
