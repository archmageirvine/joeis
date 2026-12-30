package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184615 Positive parts of the nonadjacent forms for n.
 * @author Gregory Morse
 */
public class A184615 extends LambdaSequence {

  /** Construct the sequence. */
  public A184615() {
    super(0, n -> {
      final Z m = Z.valueOf(n);
      return m.multiply(3).andNot(m).divide2();
    });
  }
}
