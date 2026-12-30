package irvine.oeis.a370;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007055;
import irvine.oeis.a056.A056458;

/**
 * A370410 Number of length-n binary strings that are the concatenation of two nonempty palindromes.
 * @author Gregory Morse
 */
public class A370410 extends Combiner {

  /** Construct the sequence. */
  public A370410() {
    super(1, new A007055().skip(1), new A056458(), SUBTRACT);
  }
}
