package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A289995 Numbers n with omega(n) &lt;= 1 such that omega(n+1) = 1 or omega(n+2) = 1.
 * @author Gregory Morse
 */
public class A289995 extends FilterSequence {

  /** Construct the sequence. */
  public A289995() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.OMEGA.z(n).compareTo(Z.valueOf(1)) <= 0) && (Functions.OMEGA.z(n
        .add(1)).equals(Z.valueOf(1)) || Functions.OMEGA.z(n.add(2)).equals(Z.valueOf(1))));
  }
}
