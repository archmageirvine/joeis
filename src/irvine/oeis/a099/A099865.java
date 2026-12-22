package irvine.oeis.a099;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099865 Numerator of sum of all elements M(i,j,k) = i*j/k, (i,j,k = 1..n). a(n) = Numerator[Sum[Sum[Sum[i*j/k,{i,1,n}],{j,1,n}],{k,1,n}]].
 * @author Gregory Morse
 */
public class A099865 extends LambdaSequence {

  /** Construct the sequence. */
  public A099865() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> Rationals.SINGLETON.sum(1, n, j -> Rationals.SINGLETON.sum(1, n,
        i -> new Q(Z.valueOf(i).multiply(j), k)))).num());
  }
}
