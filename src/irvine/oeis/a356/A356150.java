package irvine.oeis.a356;

import java.util.NavigableSet;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356150 a(n) is the sum of the positive integers whose binary expansion appears as a substring in the binary expansion of n or its complement.
 * @author Gregory Morse
 */
public class A356150 extends LambdaSequence {

  /** Construct the sequence. */
  public A356150() {
    super(1, A356150::compute);
  }

  private static Z compute(final long n) {
    final NavigableSet<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    final String word = Long.toBinaryString(n);
    values.addAll(BinarySubwords.values(word.replace('0', 'x').replace('1', '0').replace('x', '1')));
    return values.stream().reduce(Z.ZERO, Z::add);
  }
}
