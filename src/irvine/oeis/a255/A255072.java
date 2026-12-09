package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.a236.A236840;
import irvine.oeis.memory.MemorySequence;

/**
 * A255072 Number of steps to reach 0 starting with n and using the iterated process: x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255072 extends MemorySequence {

  /** Construct the sequence. */
  public A255072() {
    super(0);
  }

  private final A236840 mParent = new A236840();

  @Override
  protected Z computeNext() {
    final Z parent = mParent.next();
    return size() == 0 ? Z.ZERO : a(parent).add(1);
  }
}
