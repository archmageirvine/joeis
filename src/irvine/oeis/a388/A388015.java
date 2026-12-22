package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A388015 Numbers k that are odd multiples of 3 and non-multiples of 5, and for which sigma(k^2)/(k^2) &gt;= 5/3.
 * @author Gregory Morse
 */
public class A388015 extends FilterSequence {

  /** Construct the sequence. */
  public A388015() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      n.mod(Z.valueOf(3)).equals(Z.valueOf(0)) && (!n
        .mod(Z.valueOf(5)).equals(Z.valueOf(0))) && (Functions.SIGMA.z(1, n.pow(2)).multiply(3)
        .compareTo(n.pow(2).multiply(5)) >= 0));
  }
}
