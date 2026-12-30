package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378873 Squarefree part of A378872(n) (the discriminant of the minimal polynomial of a number whose continued fraction expansion has periodic part given by the n-th composition (in standard order)).
 * @author Gregory Morse
 */
public class A378873 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378873() {
    super(1, new A378872(), k -> Functions.CORE.z(k));
  }
}
