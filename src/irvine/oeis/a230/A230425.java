package irvine.oeis.a230;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a219.A219666;

/**
 * A230425 a(n)=0 if n is in the infinite trunk of factorial beanstalk (in A219666), otherwise 1 + number of steps to reach the farthest leaf in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A230425 extends Sequence0 {

  protected enum Statistic {
    HEIGHT, LEAVES, SIZE
  }

  private final DirectSequence mChild = DirectSequence.create(0, new A230423());
  private final CharacteristicFunction mTrunk = new CharacteristicFunction(0, new A219666());
  private final Statistic mStatistic;
  private long mN = -1;

  protected A230425(final Statistic statistic) {
    mStatistic = statistic;
  }

  /** Construct the sequence. */
  public A230425() {
    this(Statistic.HEIGHT);
  }

  @Override
  public Z next() {
    ++mN;
    if (mTrunk.next().isOne()) {
      return Z.ZERO;
    }
    final Deque<Long> queue = new ArrayDeque<>();
    queue.add(mN);
    long height = 0;
    long leaves = 0;
    while (!queue.isEmpty()) {
      ++height;
      for (int k = queue.size(); k > 0; --k) {
        final long child = mChild.a(queue.removeFirst()).longValueExact();
        if (child == 0) {
          ++leaves;
        } else {
          queue.add(child);
          queue.add(child + 1);
        }
      }
    }
    // Every internal node has two children.
    return Z.valueOf(mStatistic == Statistic.HEIGHT ? height : mStatistic == Statistic.LEAVES ? leaves : 2 * leaves - 1);
  }
}
