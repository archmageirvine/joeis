package irvine.oeis.a322;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322760 Denominator of Product_{i=1..n, j=1..n, k=1..n, m=1..n} (i+j+k+m-2)/(i+j+k+m-3).
 * @author Gregory Morse
 */
public class A322760 extends LambdaSequence {

  /** Construct the sequence. */
  public A322760() {
    super(0, n ->
      Rationals.SINGLETON.product(1, n, i -> Rationals.SINGLETON.product(1, n,
        j -> Rationals.SINGLETON.product(1, n, k -> Rationals.SINGLETON.product(1, n,
        m -> new Q(Z.valueOf(i).add(j).add(k).add(m).subtract(2), Z.valueOf(i).add(j).add(k).add(m)
        .subtract(3)))))).den());
  }
}
