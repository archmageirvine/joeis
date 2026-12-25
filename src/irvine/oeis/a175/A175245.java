package irvine.oeis.a175;

import java.util.NavigableSet;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175245 Let S be the set of distinct positive integers whose binary representations are substrings in the binary representation of n. a(n) = the number of elements of S that are coprime to all other elements of S.
 * @author Gregory Morse
 */
public class A175245 extends LambdaSequence {

  /** Construct the sequence. */
  public A175245() {
    super(1, A175245::compute);
  }

  private static Z compute(final long n) {
    final NavigableSet<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    values.remove(Z.ZERO);
    return Z.valueOf(values.stream().filter(k -> values.stream().allMatch(j -> j.equals(k) || k.gcd(j).isOne())).count());
  }
}
