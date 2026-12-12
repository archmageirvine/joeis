package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243754 Number of Dyck paths of semilength n avoiding the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243754 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243754() {
    super(0, 0, true);
  }
}
