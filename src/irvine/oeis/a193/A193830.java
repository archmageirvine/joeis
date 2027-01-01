package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193830 Even partition numbers of prime numbers.
 * @author Gregory Morse
 */
public class A193830 extends FilterSequence {

  /** Construct the sequence. */
  public A193830() {
    super(1, new SimpleTransformSequence(new A000040(), p -> Functions.PARTITIONS.z(p)), Z::isEven);
  }
}
