package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.a099.A099308;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402808 a(n) = A276085(A099308(1+n)), where A276085 is fully additive with a(p) = p#/p, and A099308 lists numbers such that zero or more applications of arithmetic derivative will yield 0.
 * @author Gregory Morse
 */
public class A402808 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402808() {
    super(1, new A099308().skip(1), Functions.PRIMORIAL_BASE_LOG::z);
  }
}
