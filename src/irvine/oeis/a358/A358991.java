package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358991 a(n) is the number of zero digits in the product of the first n odd numbers not divisible by 5.
 * @author Gregory Morse
 */
public class A358991 extends LambdaSequence {

  /** Construct the sequence. */
  public A358991() {
    super(0, n ->
      Z.valueOf(Integers.SINGLETON.product(1, n, i -> Z.valueOf(2).multiply(i).add(new Q(Z.valueOf(i)
        .subtract(3), 4).floor().multiply(2))
        .add(1)).toString(10).chars().filter(_digit -> _digit == Character.forDigit(0, 10)).count()));
  }
}
