package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A167692 The even nonisolated nonprimes.
 * @author Gregory Morse
 */
public class A167692 extends FilterSequence {

  /** Construct the sequence. */
  public A167692() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.mod(Z.valueOf(2)).equals(Z.valueOf(0)) && (!n.isProbablePrime()) && ((!n
        .subtract(1).isProbablePrime()) || (!n.add(1).isProbablePrime())));
  }
}
