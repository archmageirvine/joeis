package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A092957 In the triangle 1 / 1*2 2*3 / 1*2*3 2*3*4 3*4*5 / ... if every number k is replaced by prime(k) one gets the following triangle 2 / 6 15 / 30 105 385 / 210 1155 5005 17017 / ... Sequence contains the row sums.
 * @author Gregory Morse
 */
public class A092957 extends LambdaSequence {

  /** Construct the sequence. */
  public A092957() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, i -> Integers.SINGLETON.product(1, n,
        j -> Functions.PRIME.z(Z.valueOf(i).add(j).subtract(1)))));
  }
}
