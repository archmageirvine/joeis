package irvine.oeis.a400;

import irvine.oeis.a116.A116294;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400935 Numbers whose digits are concatenations of two consecutive numbers and products of two other consecutive numbers.
 * @author Gregory Morse
 */
public class A400935 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400935() {
    super(1, new A116294(), v -> v.multiply(v.add(1)));
  }
}
