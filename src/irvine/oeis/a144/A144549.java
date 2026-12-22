package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A144549 Triangular numbers p*(p+1)/2 with p prime such that 1+(number of prime factors of p+1) is prime.
 * @author Gregory Morse
 */
public class A144549 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A144549() {
    super(1, new FilterSequence(1, new A000040(), p -> Functions.BIG_OMEGA.z(p.add(1)).add(1).isProbablePrime()),
      Functions.TRIANGULAR::z);
  }
}
