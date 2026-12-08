package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098548;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251046 Squarefree part of A098548(n).
 * @author Gregory Morse
 */
public class A251046 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251046() {
    super(1, new A098548(), Functions.CORE::z);
  }
}
