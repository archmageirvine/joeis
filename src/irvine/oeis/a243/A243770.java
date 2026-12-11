package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243770 Number of Dyck paths of semilength n having exactly one occurrence of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243770 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243770() {
    super(1, 1, true);
  }
}
