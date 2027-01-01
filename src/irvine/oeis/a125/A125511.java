package irvine.oeis.a125;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A125511 Octagonal numbers of the form C*(3C - 2) with 3C - 2 = k^2 and C a composite number.
 * @author Gregory Morse
 */
public class A125511 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A125511() {
    super(1, new FilterSequence(1, new A000027(), k -> k.mod(3) != 0
      && !k.isOne() && !k.square().add(2).divide(3).isProbablePrime()),
      k -> k.square().multiply(k.square().add(2)).divide(3));
  }
}
