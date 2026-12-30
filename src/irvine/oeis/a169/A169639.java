package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a167.A167507;

/**
 * A169639 Write n in French (cf. A167507) and sum the letters using a=1, ..., z=26.
 * @author Gregory Morse
 */
public class A169639 extends LambdaSequence {

  /** Construct the sequence. */
  public A169639() {
    super(0, n -> Z.valueOf(A167507.letters(Math.toIntExact(n)).replace('\u00E9', 'e').chars().map(c -> c - 'a' + 1).sum()));
  }
}
