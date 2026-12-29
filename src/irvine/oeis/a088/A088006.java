package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A088006 Abundance values of numbers whose abundance is (+-1) times a prime.
 * @author Sean A. Irvine
 */
public class A088006 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A088006() {
    super(1, new A088005(), k -> Functions.SIGMA1.z(k).subtract(k.multiply2()));
  }
}

