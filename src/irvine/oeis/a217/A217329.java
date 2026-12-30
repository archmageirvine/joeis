package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A217329 Esumprimes: prime(k), where k is the sum of the first n digits of E.
 * @author Gregory Morse
 */
public class A217329 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A217329() {
    super(1, new PartialSumSequence(new A001113()), s -> Functions.PRIME.z(s));
  }
}
