package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.a099.A099678;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A100502 Primes arising in A099678.
 * @author Gregory Morse
 */
public class A100502 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A100502() {
    super(1, new A099678(), v -> new Z("10" + v + "01"));
  }
}
